package cz.poc.legal_interpreter.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AnalyzeRequest {
    @NotBlank(message = "Právní text nesmí být prázdný!")
    @Size(max = 10000, message = "Právní text je moc dlouhý.")
    private String legalText;

    @NotBlank(message = "Role uživatele nesmí být prázdná!")
    private String role;

    public String getLegalText() {
        return legalText;
    }

    public String getRole() {
        return role;
    }

    public void setLegalText(String legalText) {
        this.legalText = legalText;
    }

    public void setRole(String role) {
        this.role = role;
    }
}