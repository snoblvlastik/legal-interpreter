package cz.poc.legal_interpreter.dto;

public class AnalyzeResponse {

    private String summary, roleImpact, risks, recommendations, exceptions;

    public AnalyzeResponse(String summary, String roleImpact, String risks, String recommendations, String exceptions) {
        this.summary = summary;
        this.roleImpact = roleImpact;
        this.risks = risks;
        this.recommendations = recommendations;
        this.exceptions = exceptions;
    }

    public String getSummary() {
        return summary;
    }

    public String getRoleImpact() {
        return roleImpact;
    }

    public String getRisks() {
        return risks;
    }

    public String getRecommendations() {
        return recommendations;
    }

    public String getExceptions() {
        return exceptions;
    }
}
