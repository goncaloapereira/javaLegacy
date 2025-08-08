package novabase.itij.autoonline.data;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import novabase.itij.autoonline.data.auto._VoRefMbPedido;

public class VoRefMbPedido extends _VoRefMbPedido {

	/**
	 * 
	 */
	private static final long serialVersionUID = 776878998903802573L;

	public String getDataLimiteApr() {
		if (super.getDataLimite() == null)
			return "----";
		else {
			DateFormat dt = new SimpleDateFormat("dd-MM-yyyy");
			return dt.format(super.getDataLimite());
		}
	}

	public Date getDataPagamento() {

		try {
			return super.getDataPagamento();
		} catch (Exception e) {

		}

		return null;
	}

	public Double getValorPago() {
		try {
			return super.getValorPago();
		} catch (Exception e) {

		}

		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see novabase.itij.autoonline.data.auto._VoRefMbPedido#getData()
	 */
	public Date getData() {

		try {
			return super.getData();
		} catch (Exception e) {

		}

		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see novabase.itij.autoonline.data.auto._VoRefMbPedido#getDataLimite()
	 */
	public Date getDataLimite() {
		try {
			return super.getDataLimite();
		} catch (Exception e) {

		}

		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see novabase.itij.autoonline.data.auto._VoRefMbPedido#getEntidade()
	 */

	public String getEntidade() {
		try {
			return super.getEntidade();
		} catch (Exception e) {

		}

		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see novabase.itij.autoonline.data.auto._VoRefMbPedido#getEstado()
	 */

	public String getEstado() {
		try {
			return super.getEstado();
		} catch (Exception e) {

		}

		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see novabase.itij.autoonline.data.auto._VoRefMbPedido#getIdReferencia()
	 */

	public String getIdReferencia() {
		try {
			return super.getIdReferencia();
		} catch (Exception e) {

		}

		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see novabase.itij.autoonline.data.auto._VoRefMbPedido#getReferencia()
	 */

	public String getReferencia() {
		try {
			return super.getReferencia();
		} catch (Exception e) {

		}

		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see novabase.itij.autoonline.data.auto._VoRefMbPedido#getValor()
	 */

	public Double getValor() {
		try {
			return super.getValor();
		} catch (Exception e) {

		}

		return null;
	}
}
