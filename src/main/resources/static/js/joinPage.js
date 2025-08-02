document.addEventListener("DOMContentLoaded", () => {
    const userIdInput = document.getElementById("user-id"); // ID 수정됨
    const checkBtn = document.getElementById("checkBtn");
    const idMessage = document.getElementById("idMessage");
    const submitBtn = document.getElementById("submitBtn");

    checkBtn.addEventListener("click", async () => {
        const userId = userIdInput.value.trim();

        if (!userId) {
            idMessage.textContent = "";
            submitBtn.disabled = true;
            return;
        }

        try {
            const response = await fetch(`/check-id?userId=${encodeURIComponent(userId)}`);
            const result = await response.json();

            if (result.exists) {
                idMessage.textContent = "이미 존재하는 아이디 입니다";
                idMessage.className = "form-text text-danger";
                submitBtn.disabled = true;
            } else {
                idMessage.textContent = "사용 가능한 아이디 입니다";
                idMessage.className = "form-text text-success";
                submitBtn.disabled = false;
            }
        } catch (error) {
            idMessage.textContent = "오류가 발생했습니다";
            idMessage.className = "message error";
            submitBtn.disabled = true;
        }
    });
});
