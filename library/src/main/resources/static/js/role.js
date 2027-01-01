/* =========================================================
   اسکریپت صفحه مدیریت نقش‌ها (Thymeleaf + Modal)
   شامل: انتخاب سطح دسترسی (single select)
   ========================================================= */

document.addEventListener("DOMContentLoaded", () => {

    /* =========================================================
       ارجاع به عناصر
       ========================================================= */
    const modal      = document.getElementById("roleModal");
    const modalTitle = document.getElementById("modalTitle");
    const form       = document.getElementById("roleForm");
    const btnAdd     = document.getElementById("btnAdd");
    const btnSave    = document.getElementById("btnSave");
    const btnCancel  = document.getElementById("btnCancel");
    const modalClose = document.getElementById("modalClose");

    // دیالوگ جستجوی سطح دسترسی
    const accessLevelSearchModal    = document.getElementById("accessLevelSearchModal");
    const accessLevelSearchClose    = document.getElementById("accessLevelSearchClose");
    const btnSelectAccessLevel      = document.getElementById("btnSelectAccessLevel");
    const btnAccessLevelSearch      = document.getElementById("btnAccessLevelSearch");
    const btnAccessLevelSearchClear = document.getElementById("btnAccessLevelSearchClear");
    const accessLevelSearchBody     = document.getElementById("accessLevelSearchBody");
    const rAccessLevelDisplay       = document.getElementById("rAccessLevelDisplay");
    const rAccessLevelHidden        = document.getElementById("rAccessLevelHidden");

    /* =========================================================
       آدرس‌های API
       ========================================================= */
    const SAVE_URL   = "/role/save";
    const UPDATE_URL = "/role/update";
    const API_URL    = "/role/api/";
    const ACCESS_LEVEL_SEARCH_URL = "/role/api/access-levels/search";

    /* =========================================================
       وضعیت سطح دسترسی انتخاب‌شده (تکی)
       ========================================================= */
    let selectedAccessLevel = null; // {id, accessLevelTitle}

    /* =========================================================
       باز کردن دیالوگ افزودن
       ========================================================= */
    function openAddDialog() {
        modalTitle.textContent = "افزودن نقش";
        form.reset();
        form.action = SAVE_URL;

        document.getElementById("rId").value = "";
        document.getElementById("rVersion").value = "";

        selectedAccessLevel = null;
        renderSelectedAccessLevel();

        modal.classList.add("open");
    }

    /* =========================================================
       باز کردن دیالوگ ویرایش
       ========================================================= */
    async function openEditDialog(id) {
        try {
            const res = await fetch(API_URL + id, {
                headers: { "Accept": "application/json" }
            });
            if (!res.ok) throw new Error("خطا در دریافت اطلاعات");

            const role = await res.json();

            modalTitle.textContent = "ویرایش نقش";
            form.action = UPDATE_URL;

            document.getElementById("rId").value = role.id ?? "";
            document.getElementById("rVersion").value = role.version ?? "";
            document.getElementById("rRoleFaName").value = role.roleFaName ?? "";
            document.getElementById("rRoleEnName").value = role.roleEnName ?? "";

            // ✅ پر کردن سطح دسترسی از accessLevels (لیست) — اولین عضو
            if (role.accessLevels && role.accessLevels.length > 0) {
                selectedAccessLevel = {
                    id: role.accessLevels[0].id,
                    accessLevelTitle: role.accessLevels[0].accessLevelTitle ?? ""
                };
            } else {
                selectedAccessLevel = null;
            }
            renderSelectedAccessLevel();

            modal.classList.add("open");
        } catch (err) {
            console.error(err);
            showToast("خطا در دریافت اطلاعات نقش", "error");
        }
    }

    /* =========================================================
       بستن دیالوگ
       ========================================================= */
    function closeDialog() {
        modal.classList.remove("open");
        form.reset();
        document.getElementById("rId").value = "";
        document.getElementById("rVersion").value = "";

        selectedAccessLevel = null;
        renderSelectedAccessLevel();
    }

    /* =========================================================
       ارسال فرم
       ========================================================= */
    function submitForm() {
        if (!form.reportValidity()) return;

        const roleFaName = document.getElementById("rRoleFaName").value.trim();
        const roleEnName = document.getElementById("rRoleEnName").value.trim();

        if (!roleFaName) {
            showToast("نام نقش (فارسی) الزامی است", "error");
            return;
        }
        if (!/^[a-zA-Z0-9._-]{3,50}$/.test(roleEnName)) {
            showToast("نام نقش (انگلیسی) باید ۳ تا ۵۰ کاراکتر و شامل حروف انگلیسی، اعداد، نقطه، زیرخط یا خط تیره باشد", "error");
            return;
        }

        form.submit();
    }

    /* =========================================================
       دیالوگ جستجوی سطح دسترسی
       ========================================================= */
    function openAccessLevelSearchDialog() {
        accessLevelSearchModal.classList.add("open");
        searchAccessLevels();
    }

    function closeAccessLevelSearchDialog() {
        accessLevelSearchModal.classList.remove("open");
        document.getElementById("asAccessLevelTitle").value = "";
        accessLevelSearchBody.innerHTML = `
            <tr>
                <td colspan="3" style="text-align:center;padding:30px;color:#6b7280;">
                    🔍 برای جستجو، فیلترها را وارد کنید و دکمه جستجو را بزنید
                </td>
            </tr>`;
    }

    async function searchAccessLevels() {
        const accessLevelTitle = document.getElementById("asAccessLevelTitle").value.trim();

        const params = new URLSearchParams();
        if (accessLevelTitle) params.append("accessLevelTitle", accessLevelTitle);

        accessLevelSearchBody.innerHTML = `
            <tr>
                <td colspan="3" style="text-align:center;padding:30px;color:#6b7280;">
                    در حال جستجو...
                </td>
            </tr>`;

        try {
            const res = await fetch(ACCESS_LEVEL_SEARCH_URL + "?" + params.toString(), {
                headers: { "Accept": "application/json" }
            });
            if (!res.ok) throw new Error("خطا در جستجوی سطح دسترسی");

            const accessLevels = await res.json();

            if (!accessLevels || accessLevels.length === 0) {
                accessLevelSearchBody.innerHTML = `
                    <tr>
                        <td colspan="3" style="text-align:center;padding:30px;color:#6b7280;">
                            📭 هیچ سطح دسترسی یافت نشد
                        </td>
                    </tr>`;
                return;
            }

            accessLevelSearchBody.innerHTML = accessLevels.map((al, idx) => {
                const isSelected = selectedAccessLevel && selectedAccessLevel.id === al.id;
                return `
                    <tr>
                        <td>${idx + 1}</td>
                        <td dir="ltr">${escapeHtml(al.accessLevelTitle)}</td>
                        <td>
                            <button type="button" class="btn btn-sm btn-primary"
                                    onclick="selectAccessLevel(${al.id}, '${escapeHtml(al.accessLevelTitle)}')">
                                ${isSelected ? "✅ انتخاب شده" : "✅ انتخاب"}
                            </button>
                        </td>
                    </tr>
                `;
            }).join("");
        } catch (err) {
            console.error(err);
            accessLevelSearchBody.innerHTML = `
                <tr>
                    <td colspan="3" style="text-align:center;padding:30px;color:#ef4444;">
                        ⚠️ خطا در جستجوی سطح دسترسی
                    </td>
                </tr>`;
            showToast("خطا در جستجوی سطح دسترسی", "error");
        }
    }

    window.selectAccessLevel = function (id, accessLevelTitle) {
        // انتخاب تکی: اگر همان انتخاب شده باشد، لغو می‌شود
        if (selectedAccessLevel && selectedAccessLevel.id === id) {
            selectedAccessLevel = null;
            showToast("سطح دسترسی از انتخاب حذف شد", "info");
        } else {
            selectedAccessLevel = { id, accessLevelTitle };
            showToast("سطح دسترسی انتخاب شد", "success");
        }
        renderSelectedAccessLevel();
        searchAccessLevels(); // به‌روزرسانی وضعیت دکمه‌ها
    };

    /* =========================================================
       رندر سطح دسترسی انتخاب‌شده در فرم اصلی
       ========================================================= */
    function renderSelectedAccessLevel() {
        if (!selectedAccessLevel) {
            rAccessLevelDisplay.innerHTML = `<span style="color:#9ca3af;font-size:0.85rem;">سطح دسترسی انتخاب نشده است</span>`;
            rAccessLevelHidden.innerHTML = "";
        } else {
            rAccessLevelDisplay.innerHTML = `
                <span class="badge badge-blue" style="display:inline-flex;align-items:center;gap:6px;padding:4px 10px;">
                    ${escapeHtml(selectedAccessLevel.accessLevelTitle)}
                    <button type="button" class="access-level-remove"
                            style="background:none;border:none;cursor:pointer;color:inherit;font-size:1.1rem;line-height:1;padding:0 2px;">×</button>
                </span>
            `;
            // ✅ نام درست برای binding به List<AccessLevel>
            rAccessLevelHidden.innerHTML = `
                <input type="hidden" name="accessLevels[0].id" value="${selectedAccessLevel.id}" />
            `;
        }

        document.querySelectorAll(".access-level-remove").forEach(btn => {
            btn.addEventListener("click", (e) => {
                e.preventDefault();
                selectedAccessLevel = null;
                renderSelectedAccessLevel();
                if (accessLevelSearchModal.classList.contains("open")) {
                    searchAccessLevels();
                }
            });
        });
    }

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

    // دیالوگ سطح دسترسی
    if (btnSelectAccessLevel)      btnSelectAccessLevel.addEventListener("click", openAccessLevelSearchDialog);
    if (accessLevelSearchClose)    accessLevelSearchClose.addEventListener("click", closeAccessLevelSearchDialog);
    if (btnAccessLevelSearch)      btnAccessLevelSearch.addEventListener("click", searchAccessLevels);
    if (btnAccessLevelSearchClear) btnAccessLevelSearchClear.addEventListener("click", () => {
        document.getElementById("asAccessLevelTitle").value = "";
        searchAccessLevels();
    });

    if (accessLevelSearchModal) {
        accessLevelSearchModal.addEventListener("click", (e) => {
            if (e.target === accessLevelSearchModal) closeAccessLevelSearchDialog();
        });
    }

    // کلید Escape
    document.addEventListener("keydown", (e) => {
        if (e.key === "Escape") {
            if (accessLevelSearchModal?.classList.contains("open")) {
                closeAccessLevelSearchDialog();
            } else if (modal?.classList.contains("open")) {
                closeDialog();
            }
        }
    });

    // جستجو با Enter در دیالوگ سطح دسترسی
    const asTitle = document.getElementById("asAccessLevelTitle");
    if (asTitle) {
        asTitle.addEventListener("keydown", (e) => {
            if (e.key === "Enter") {
                e.preventDefault();
                searchAccessLevels();
            }
        });
    }

    /* =========================================================
       حذف خودکار پیام‌ها
       ========================================================= */
    document.querySelectorAll(".toast").forEach((el) => {
        setTimeout(() => {
            el.style.opacity = "0";
            el.style.transform = "translateX(-20px)";
            el.style.transition = "all .3s";
            setTimeout(() => el.remove(), 300);
        }, 3500);
    });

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