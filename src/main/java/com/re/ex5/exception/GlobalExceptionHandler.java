package com.re.ex5.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String handleFileUploadError(RedirectAttributes ra) {
        ra.addFlashAttribute("errorMessage", "Banner quá lớn! Giới hạn tối đa là 10MB.");
        return "redirect:/combo/form";
    }

    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalState(IllegalStateException e, RedirectAttributes ra) {
        if (e.getMessage().contains("exceeds maximum size")) {
            ra.addFlashAttribute("errorMessage", "Dung lượng request vượt quá mức cho phép!");
        } else {
            ra.addFlashAttribute("errorMessage", "Lỗi hệ thống: " + e.getMessage());
        }
        return "redirect:/combo/form";
    }
}
