// script.js
window.onload = function() {
    // 获取账号、密码和发送按钮的DOM元素
    var accountInput = document.getElementById("account");
    var passwordInput = document.getElementById("password");
    var sendBtn = document.getElementById("sendBtn");

    // (4) 鼠标悬停获得焦点
    if(accountInput) {
        accountInput.addEventListener("mouseover", function() {
            this.focus();
        });
    }
    if(passwordInput) {
        passwordInput.addEventListener("mouseover", function() {
            this.focus();
        });
    }

    // (5) 点击“发送”按钮，跳转到 success.html
    if(sendBtn) {
        sendBtn.addEventListener("click", function() {
            // 跳转到成功页面
            window.location.href = "success.html";
        });
    }
};