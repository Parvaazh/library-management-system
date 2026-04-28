const dueDateInput = document.querySelector("[data-default-due-days]");

if (dueDateInput && !dueDateInput.value) {
    const dueDays = Number(dueDateInput.dataset.defaultDueDays || 14);
    const dueDate = new Date();
    dueDate.setDate(dueDate.getDate() + dueDays);
    dueDateInput.value = dueDate.toISOString().slice(0, 10);
}

document.querySelectorAll(".flash").forEach((message) => {
    setTimeout(() => {
        message.style.opacity = "0";
        message.style.transform = "translateY(-6px)";
    }, 3500);
});
