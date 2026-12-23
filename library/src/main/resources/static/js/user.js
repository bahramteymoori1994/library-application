/* =========================================================
   اسکریپت صفحه مدیریت کاربران (Thymeleaf + Modal)
   ========================================================= */

document.addEventListener("DOMContentLoaded", () => {

    /* =========================================================
       ارجاع به عناصر
       ========================================================= */
    const modal      = document.getElementById("userModal");
    const modalTitle = document.getElementById("modalTitle");
    const form       = document.getElementById("userForm");
    const btnAdd     = document.getElementById("btnAdd");
    const btnSave    = document.getElementById("btnSave");
    const btnCancel  = document.getElementById("btnCancel");
    const modalClose = document.getElementById("modalClose");

    const personSearchModal    = document.getElementById("personSearchModal");
    const personSearchClose    = document.getElementById("personSearchClose");
    const btnSelectPerson      = document.getElementById("btnSelectPerson");
    const btnPersonSearch      = document.getElementById("btnPersonSearch");
    const btnPersonSearchClear = document.getElementById("btnPersonSearchClear");
    const personSearchBody     = document.getElementById("personSearchBody");

    const SAVE_URL          = "/user/save";
    const UPDATE_URL        = "/user/update";
    const API_URL           = "/user/api/";
    const PERSON_SEARCH_URL = "/user/api/persons/search";
    const PERSON_API_URL    = "/user/api/person/";

    /* =========================================================
       باز کردن دیالوگ افزودن
       ========================================================= */
    function openAddDialog() {
        modalTitle.textContent = "افزودن کاربر";
        form.reset();
        form.action = SAVE_URL;

        // پاک کردن فیلدهای مخفی
        document.getElementById("uId").value = "";
        document.getElementById("uVersion").value = "";
        document.getElementById("uPersonId").value = "";
        document.getElementById("uPersonDisplay").value = "";

        modal.classList.add("open");
    }

    /* =========================================================
       باز کردن دیالوگ ویرایش با دریافت اطلاعات از سرور
       ========================================================= */
    async function openEditDialog(id) {
        try {
            const res = await fetch(API_URL + id, { headers: { "Accept": "application/json" } });
            if (!res.ok) throw new Error("خطا در دریافت اطلاعات");

            const user = await res.json();

            modalTitle.textContent = "ویرایش کاربر";
            form.action = UPDATE_URL;

            // پر کردن فیلدهای مخفی
            document.getElementById("uId").value = user.id ?? "";
            document.getElementById("uVersion").value = user.version ?? "";

            // پر کردن فیلدهای اصلی
            document.getElementById("uUsername").value = user.username ?? "";
            document.getElementById("uPassword").value = ""; // رمز عبور برای امنیت خالی می‌ماند
            document.getElementById("uEmail").value = user.email ?? "";
            document.getElementById("uActiveStatus").value = user.activeStatus ?? "";

            // شخص مرتبط (person از نوع Person است)
            if (user.person != null) {
                document.getElementById("uPersonId").value = user.person.id ?? "";
                document.getElementById("uPersonDisplay").value =
                    `${user.person.firstName ?? ""} ${user.person.lastName ?? ""} - ${user.person.nationalCode ?? ""}`;
            } else {
                document.getElementById("uPersonId").value = "";
                document.getElementById("uPersonDisplay").value = "";
            }

            modal.classList.add("open");
        } catch (err) {
            console.error(err);
            showToast("خطا در دریافت اطلاعات کاربر", "error");
        }
    }

    /* =========================================================
       بستن دیالوگ کاربر
       ========================================================= */
    function closeDialog() {
        modal.classList.remove("open");
        form.reset();
        document.getElementById("uId").value = "";
        document.getElementById("uVersion").value = "";
        document.getElementById("uPersonId").value = "";
        document.getElementById("uPersonDisplay").value = "";
    }

    /* =========================================================
       ارسال فرم (ذخیره / ویرایش)
       ========================================================= */
    function submitForm() {
        if (!form.reportValidity()) return;

        const username = document.getElementById("uUsername").value.trim();
        const password = document.getElementById("uPassword").value;
        const email    = document.getElementById("uEmail").value.trim();

        // اعتبارسنجی نام کاربری
        if (!/^[a-zA-Z0-9._-]{3,30}$/.test(username)) {
            showToast("نام کاربری باید ۳ تا ۳۰ کاراکتر و شامل حروف انگلیسی، اعداد، نقطه، زیرخط یا خط تیره باشد", "error");
            return;
        }

        // اعتبارسنجی رمز عبور (فقط اگر وارد شده باشد)
        if (password && !/^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,200}$/.test(password)) {
            showToast("رمز عبور باید حداقل ۸ کاراکتر و شامل حروف بزرگ، کوچک، عدد و کاراکتر خاص باشد", "error");
            return;
        }

        // اعتبارسنجی ایمیل
        if (!/^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/.test(email)) {
            showToast("ساختار ایمیل معتبر نیست", "error");
            return;
        }

        form.submit();
    }

    /* =========================================================
       دیالوگ جستجوی شخص
       ========================================================= */
    function openPersonSearchDialog() {
        personSearchModal.classList.add("open");
        searchPersons();
    }

    function closePersonSearchDialog() {
        personSearchModal.classList.remove("open");
        document.getElementById("psFirstName").value = "";
        document.getElementById("psLastName").value = "";
        document.getElementById("psNationalCode").value = "";
        personSearchBody.innerHTML = `
            <tr>
                <td colspan="6" style="text-align:center;padding:30px;color:#6b7280;">
                    🔍 برای جستجو، فیلترها را وارد کنید و دکمه جستجو را بزنید
                </td>
            </tr>`;
    }

    async function searchPersons() {
        const firstName    = document.getElementById("psFirstName").value.trim();
        const lastName     = document.getElementById("psLastName").value.trim();
        const nationalCode = document.getElementById("psNationalCode").value.trim();

        const params = new URLSearchParams();
        if (firstName)    params.append("firstName", firstName);
        if (lastName)     params.append("lastName", lastName);
        if (nationalCode) params.append("nationalCode", nationalCode);

        personSearchBody.innerHTML = `
            <tr>
                <td colspan="6" style="text-align:center;padding:30px;color:#6b7280;">
                    در حال جستجو...
                </td>
            </tr>`;

        try {
            const res = await fetch(PERSON_SEARCH_URL + "?" + params.toString(), {
                headers: { "Accept": "application/json" }
            });
            if (!res.ok) throw new Error("خطا در جستجوی شخص");

            const persons = await res.json();

            if (!persons || persons.length === 0) {
                personSearchBody.innerHTML = `
                    <tr>
                        <td colspan="6" style="text-align:center;padding:30px;color:#6b7280;">
                            📭 هیچ شخصی یافت نشد
                        </td>
                    </tr>`;
                return;
            }

            personSearchBody.innerHTML = persons.map((p, idx) => `
                <tr>
                    <td>${idx + 1}</td>
                    <td>${escapeHtml(p.firstName)}</td>
                    <td>${escapeHtml(p.lastName)}</td>
                    <td dir="ltr">${escapeHtml(p.nationalCode)}</td>
                    <td dir="ltr">${escapeHtml(p.phoneNumber)}</td>
                    <td>
                        <button type="button" class="btn btn-sm btn-primary"
                                onclick="selectPerson(${p.id})">
                            ✅ انتخاب
                        </button>
                    </td>
                </tr>
            `).join("");
        } catch (err) {
            console.error(err);
            personSearchBody.innerHTML = `
                <tr>
                    <td colspan="6" style="text-align:center;padding:30px;color:#ef4444;">
                        ⚠️ خطا در جستجوی شخص
                    </td>
                </tr>`;
            showToast("خطا در جستجوی شخص", "error");
        }
    }

    /* =========================================================
       انتخاب شخص از دیالوگ
       ========================================================= */
    window.selectPerson = async function (id) {
        try {
            const res = await fetch(PERSON_API_URL + id, {
                headers: { "Accept": "application/json" }
            });
            if (!res.ok) throw new Error("خطا در دریافت اطلاعات شخص");

            const person = await res.json();

            document.getElementById("uPersonId").value = person.id ?? "";
            document.getElementById("uPersonDisplay").value =
                `${person.firstName ?? ""} ${person.lastName ?? ""} - ${person.nationalCode ?? ""}`;

            closePersonSearchDialog();
            showToast("شخص انتخاب شد", "success");
        } catch (err) {
            console.error(err);
            showToast("خطا در انتخاب شخص", "error");
        }
    };

    /* =========================================================
       رویدادها
       ========================================================= */
    if (btnAdd)     btnAdd.addEventListener("click", openAddDialog);
    if (btnSave)    btnSave.addEventListener("click", submitForm);
    if (btnCancel)  btnCancel.addEventListener("click", closeDialog);
    if (modalClose) modalClose.addEventListener("click", closeDialog);

    if (modal) {
        modal.addEventListener("click", (e) => {
            if (e.target === modal) closeDialog();
        });
    }

    // رویدادهای دیالوگ جستجوی شخص
    if (btnSelectPerson)      btnSelectPerson.addEventListener("click", openPersonSearchDialog);
    if (personSearchClose)    personSearchClose.addEventListener("click", closePersonSearchDialog);
    if (btnPersonSearch)      btnPersonSearch.addEventListener("click", searchPersons);
    if (btnPersonSearchClear) btnPersonSearchClear.addEventListener("click", () => {
        document.getElementById("psFirstName").value = "";
        document.getElementById("psLastName").value = "";
        document.getElementById("psNationalCode").value = "";
        searchPersons();
    });

    if (personSearchModal) {
        personSearchModal.addEventListener("click", (e) => {
            if (e.target === personSearchModal) closePersonSearchDialog();
        });
    }

    // کلید Escape
    document.addEventListener("keydown", (e) => {
        if (e.key === "Escape") {
            if (personSearchModal?.classList.contains("open")) {
                closePersonSearchDialog();
            } else if (modal?.classList.contains("open")) {
                closeDialog();
            }
        }
    });

    // جستجو با Enter در دیالوگ شخص
    ["psFirstName", "psLastName", "psNationalCode"].forEach(id => {
        const el = document.getElementById(id);
        if (el) {
            el.addEventListener("keydown", (e) => {
                if (e.key === "Enter") {
                    e.preventDefault();
                    searchPersons();
                }
            });
        }
    });

    /* =========================================================
       حذف خودکار پیام‌های موفقیت / خطا
       ========================================================= */
    document.querySelectorAll(".toast").forEach((el) => {
        setTimeout(() => {
            el.style.opacity = "0";
            el.style.transform = "translateX(-20px)";
            el.style.transition = "all .3s";
            setTimeout(() => el.remove(), 300);
        }, 3500);
    });

    /* =========================================================
       در دسترس قرار دادن openEditDialog برای onclick در HTML
       ========================================================= */
    window.openEditDialog = openEditDialog;

});

/* =========================================================
   توابع کمکی
   ========================================================= */
function escapeHtml(str) {
    if (str == null) return "";
    return String(str)
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;");
}

function showToast(message, type = "info") {
    let wrap = document.getElementById("toastWrap");
    if (!wrap) {
        wrap = document.createElement("div");
        wrap.id = "toastWrap";
        wrap.className = "toast-wrap";
        document.body.appendChild(wrap);
    }

    const el = document.createElement("div");
    el.className = `toast ${type}`;
    el.textContent = message;
    wrap.appendChild(el);

    setTimeout(() => {
        el.style.opacity = "0";
        el.style.transform = "translateX(-20px)";
        el.style.transition = "all .3s";
        setTimeout(() => el.remove(), 300);
    }, 3000);
}