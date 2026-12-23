/* =========================================================
   اسکریپت صفحه مدیریت اشخاص (Thymeleaf + Modal)
   ========================================================= */

document.addEventListener("DOMContentLoaded", () => {

    /* =========================================================
       ارجاع به عناصر
       ========================================================= */
    const modal      = document.getElementById("personModal");
    const modalTitle = document.getElementById("modalTitle");
    const form       = document.getElementById("personForm");
    const btnAdd     = document.getElementById("btnAdd");
    const btnSave    = document.getElementById("btnSave");
    const btnCancel  = document.getElementById("btnCancel");
    const modalClose = document.getElementById("modalClose");

    const SAVE_URL   = "/person/save";
    const UPDATE_URL = "/person/update";
    const API_URL    = "/person/api/";

    /* =========================================================
       باز کردن دیالوگ افزودن
       ========================================================= */
    function openAddDialog() {
        modalTitle.textContent = "افزودن شخص";
        form.reset();
        form.action = SAVE_URL;

        // پاک کردن فیلدهای مخفی
        document.getElementById("pId").value = "";
        document.getElementById("pVersion").value = "";

        modal.classList.add("open");
    }

    /* =========================================================
       باز کردن دیالوگ ویرایش با دریافت اطلاعات از سرور
       ========================================================= */
    async function openEditDialog(id) {
        try {
            const res = await fetch(API_URL + id, { headers: { "Accept": "application/json" } });
            if (!res.ok) throw new Error("خطا در دریافت اطلاعات");

            const person = await res.json();

            modalTitle.textContent = "ویرایش شخص";
            form.action = UPDATE_URL;

            // پر کردن فیلدهای مخفی (شامل version برای قفل خوش‌بینانه)
            document.getElementById("pId").value = person.id ?? "";
            document.getElementById("pVersion").value = person.version ?? "";

            // پر کردن فیلدهای اصلی
            document.getElementById("pFirstName").value = person.firstName ?? "";
            document.getElementById("pLastName").value = person.lastName ?? "";
            document.getElementById("pNationalCode").value = person.nationalCode ?? "";
            document.getElementById("pIdentityNumber").value = person.identityNumber ?? "";
            document.getElementById("pBirthPlace").value = person.birthPlace ?? "";
            document.getElementById("pFatherName").value = person.fatherName ?? "";
            document.getElementById("pBirthDate").value = person.birthDate ?? "";
            document.getElementById("pGender").value = person.gender ?? "";
            document.getElementById("pPhoneNumber").value = person.phoneNumber ?? "";
            document.getElementById("pPhone").value = person.phone ?? "";
            document.getElementById("pMarriageStatus").value = person.marriageStatus ?? "";
            document.getElementById("pMilitaryServiceStatus").value = person.militaryServiceStatus ?? "";

            modal.classList.add("open");
        } catch (err) {
            console.error(err);
            showToast("خطا در دریافت اطلاعات شخص", "error");
        }
    }

    /* =========================================================
       بستن دیالوگ
       ========================================================= */
    function closeDialog() {
        modal.classList.remove("open");
        form.reset();
        document.getElementById("pId").value = "";
        document.getElementById("pVersion").value = "";
    }

    /* =========================================================
       ارسال فرم (ذخیره / ویرایش)
       ========================================================= */
    function submitForm() {
        if (!form.reportValidity()) return;

        const nationalCode = document.getElementById("pNationalCode").value.trim();
        const phoneNumber  = document.getElementById("pPhoneNumber").value.trim();

        if (!/^[0-9]{10}$/.test(nationalCode)) {
            showToast("کد ملی باید ۱۰ رقم باشد", "error");
            return;
        }
        if (!/^[0-9]{11}$/.test(phoneNumber)) {
            showToast("تلفن همراه باید ۱۱ رقم باشد", "error");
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