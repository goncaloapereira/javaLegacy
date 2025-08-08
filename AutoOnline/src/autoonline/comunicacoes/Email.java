package autoonline.comunicacoes;

import org.apache.commons.lang.StringUtils;

public class Email {

    public static final String EMAIL_ADDRESS_PATTERN = "\\b^['_a-z0-9-\\+]+(\\.['_a-z0-9-\\+]+)*@[a-z0-9-]+(\\.[a-z0-9-]+)*\\.([a-z]{2}|aero|arpa|asia|biz|com|coop|edu|gov|info|int|jobs|mil|mobi|museum|name|nato|net|org|pro|tel|travel|xxx)$\\b";

    private String emailFrom;
    private String emailTo;
    private String emailSubject;
    private String emailCC;
    private String emailBCC;
    private String emailBody;
    private String emailBodySMS;
    private String emailSubjectSMS;
    private String emailFromSMS;
    private String emailToSMS;

    public Email() {
    }

    public Email(String emailTo) {
        if (StringUtils.isEmpty(emailTo)) {
            throw new NullPointerException("email adrress cannot be null or empty.");
        }
        this.emailTo = emailTo;
    }

    public String getEmailFrom() {
        return (emailFrom == null) ? "" : emailFrom;
    }

    public void setEmailFrom(String From) {
        this.emailFrom = From;
    }

    public String getEmailTo() {
        return (emailTo == null) ? "" : emailTo;
    }

    public void setEmailTo(String To) {
        this.emailTo = To;
    }

    public String getEmailCC() {
        return (emailCC == null) ? "" : emailCC;
    }

    public void setEmailCC(String CC) {
        this.emailCC = CC;
    }

    public String getEmailBCC() {
        return (emailBCC == null) ? "" : emailBCC;
    }

    public void setEmailBCC(String BCC) {
        this.emailCC = BCC;
    }

    public String getEmailSubject() {
        return (emailSubject == null) ? "" : emailSubject;
    }

    public void setEmailSubject(String Subject) {
        this.emailSubject = Subject;
    }

    public String getEmailBody() {
        return (emailBody == null) ? "" : emailBody;
    }

    public void setEmailBody(String Body) {
        this.emailBody = Body;
    }

    public String getEmailBodySMS() {
        return (emailBodySMS == null) ? "" : emailBodySMS;
    }

    public void setEmailBodySMS(String BodySMS) {
        this.emailBodySMS = BodySMS;
    }

    public String getEmailSubjectSMS() {
        return (emailSubjectSMS == null) ? "" : emailSubjectSMS;
    }

    public void setEmailSubjectSMS(String SubjectSMS) {
        this.emailSubjectSMS = SubjectSMS;
    }

    public String getEmailFromSMS() {
        return (emailFromSMS == null) ? "" : emailFromSMS;
    }

    public void setEmailFromSMS(String FromSMS) {
        this.emailFromSMS = FromSMS;
    }

    public String getEmailToSMS() {
        return (emailToSMS == null) ? "" : emailToSMS;
    }

    public void setEmailToSMS(String ToSMS) {
        this.emailToSMS = ToSMS;
    }

    public static boolean isValid(final String email) {
        return StringUtils.isBlank(email) ? false : email.matches(EMAIL_ADDRESS_PATTERN);
    }

}
