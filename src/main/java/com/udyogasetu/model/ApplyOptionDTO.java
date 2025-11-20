package com.udyogasetu.model; // use your actual package

public class ApplyOptionDTO {
    private String publisher;
    private String applyLink;
    private boolean isDirect;

    public ApplyOptionDTO() {}

    public ApplyOptionDTO(String publisher, String applyLink, boolean isDirect) {
        this.publisher = publisher;
        this.applyLink = applyLink;
        this.isDirect = isDirect;
    }
    public String getPublisher() {return publisher;}
    public String getApplyLink() {return applyLink;}
    public boolean isDirect() {return isDirect; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public void setApplyLink(String applyLink) {this.applyLink = applyLink;}
    public void setDirect(boolean direct) { this.isDirect = direct; }
}

