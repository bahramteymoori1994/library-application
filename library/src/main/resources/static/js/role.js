/* =========================================================
   اسکریپت صفحه مدیریت نقش‌ها (Thymeleaf + Modal)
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

    const SAVE_URL   = "/role/save";
    const UPDATE_URL = "/role/update";
    const API_URL    = "/role/api/";

    /* =========================================================
       باز کردن دیالوگ افزودن
       ========================================================= */
    function openAddDialog() {
        modalTitle.textContent = "افزودن نقش";
        form.reset();
        form.action = SAVE_URL;

        // پاک کردن فیلدهای مخفی
        document.getElementById("rId").value = "";
        document.getElementById("rVersion").value = "";

        modal.classList.add("open");
    }

    /* =========================================================
       باز کردن دیالوگ ویرایش با دریافت اطلاعات از سرور
       ========================================================= */
    async function openEditDialog(id) {
        try {
            const res = await fetch(API_URL + id, { headers: { "Accept": "application/json" } });
            if (!res.ok) throw new Error("خطا در دریافت اطلاعات");

            const role = await res.json();

            modalTitle.textContent = "ویرایش نقش";
            form.action = UPDATE_URL;

            // پر کردن فیلدهای مخفی
            document.getElementById("rId").value = role.id ?? "";
            document.getElementById("rVersion").value = role.version ?? "";

            // پر کردن فیلدهای اصلی
            document.getElementById("rRoleFaName").value = role.roleFaName ?? "";
            document.getElementById("rRoleEnName").value = role.roleEnName ?? "";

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
    }

    /* =========================================================
       ارسال فرم (ذخیره / ویرایش)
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

    document.addEventListener("keydown", (e) => {
        if (e.key === "Escape" && modal?.classList.contains("open")) {
            closeDialog();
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
   تابع نمایش اعلان (Toast)
   ========================================================= */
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