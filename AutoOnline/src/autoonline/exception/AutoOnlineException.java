package autoonline.exception;

public class AutoOnlineException extends Exception {

	private static final long serialVersionUID = 1L;
	
	private String errorCode = null;
	
	public AutoOnlineException() {
	}

	public AutoOnlineException(String exceptionMessage) {
		super(exceptionMessage);
	}

	public AutoOnlineException(Throwable arg0) {
		super(arg0);
	}

	public AutoOnlineException(String exceptionMessage, Throwable arg1) {
		super(exceptionMessage, arg1);
	}

	public AutoOnlineException(String exceptionMessage, String errorCode) {
		super(exceptionMessage);
		this.setErrorCode(errorCode);
	}

	public AutoOnlineException(String exceptionMessage, String errorCode, Throwable arg1) {
		super(exceptionMessage, arg1);
		this.setErrorCode(errorCode);
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorCode() {
		return errorCode;
	}

}
