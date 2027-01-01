/* =========================================================
   اسکریپت صفحه مدیریت سطح دسترسی (Thymeleaf + Modal)
   ========================================================= */

document.addEventListener("DOMContentLoaded", () => {

    /* =========================================================
       ارجاع به عناصر
       ========================================================= */
    const modal      = document.getElementById("accessLevelModal");
    const modalTitle = document.getElementById("modalTitle");
    const form       = document.getElementById("accessLevelForm");
    const btnAdd     = document.getElementById("btnAdd");
    const btnSave    = document.getElementById("btnSave");
    const btnCancel  = document.getElementById("btnCancel");
    const modalClose = document.getElementById("modalClose");

    const SAVE_URL   = "/access-level/save";
    const UPDATE_URL = "/access-level/update";
    const API_URL    = "/access-level/api/";

    /* =========================================================
       باز کردن دیالوگ افزودن
       ========================================================= */
    function openAddDialog() {
        modalTitle.textContent = "افزودن سطح دسترسی";
        form.reset();
        form.action = SAVE_URL;

        // پاک کردن فیلدهای مخفی
        document.getElementById("alId").value = "";
        document.getElementById("alVersion").value = "";

        modal.classList.add("open");
    }

    /* =========================================================
       باز کردن دیالوگ ویرایش با دریافت اطلاعات از سرور
       ========================================================= */
    async function openEditDialog(id) {
        try {
            const res = await fetch(API_URL + id, {
                headers: { "Accept": "application/json" }
            });
            if (!res.ok) throw new Error("خطا در دریافت اطلاعات");

            const accessLevel = await res.json();

            modalTitle.textContent = "ویرایش سطح دسترسی";
            form.action = UPDATE_URL;

            // پر کردن فیلدهای مخفی
            document.getElementById("alId").value = accessLevel.id ?? "";
            document.getElementById("alVersion").value = accessLevel.version ?? "";

            // پر کردن فیلد اصلی
            document.getElementById("alAccessLevelTitle").value =
                accessLevel.accessLevelTitle ?? "";

            modal.classList.add("open");
        } catch (err) {
            console.error(err);
            showToast("خطا در دریافت اطلاعات سطح دسترسی", "error");
        }
    }

    /* =========================================================
       بستن دیالوگ
       ========================================================= */
    function closeDialog() {
        modal.classList.remove("open");
        form.reset();
        document.getElementById("alId").value = "";
        document.getElementById("alVersion").value = "";
    }

    /* =========================================================
       ارسال فرم (ذخیره / ویرایش)
       ========================================================= */
    function submitForm() {
        if (!form.reportValidity()) return;

        const accessLevelTitle =
            document.getElementById("alAccessLevelTitle").value.trim();

        if (!accessLevelTitle) {
            showToast("عنوان سطح دسترسی الزامی است", "error");
            return;
        }
        if (accessLevelTitle.length < 3 || accessLevelTitle.length > 50) {
            showToast("عنوان سطح دسترسی باید بین ۳ تا ۵۰ کاراکتر باشد", "error");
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