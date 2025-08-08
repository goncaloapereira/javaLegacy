package tests;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.activation.DataHandler;

import novabase.itij.autoonline.ws.WsServiceFactory;
/*import novabase.itij.autoonline.ws.certidao.AOCertPermanenteInput;
import novabase.itij.autoonline.ws.certidao.AOCertPermanenteInputType;
import novabase.itij.autoonline.ws.certidao.AOCertPermanenteOutputType;
import novabase.itij.autoonline.ws.certidao.MatriculaI;
import novabase.itij.autoonline.ws.certidao.WsCertidaoPermanente_Service;*/

//import org.junit.Test;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.desencrypter.DesEncrypter;


public class GetDigitalCertificateTest {

	//@Test
	public void test1() {
		String chave = "4594-2463-7687";
		try {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
			Date init = formatter.parse("20081105");
			Date end = formatter.parse("20090507");
		/*	WsCertidaoPermanente_Service service = WsServiceFactory.getWsCertidaoPermanente();
			@SuppressWarnings("unused")
			AppProperties props = new AppProperties();
			AOCertPermanenteInput in = new AOCertPermanenteInput();
			AOCertPermanenteInputType input = new AOCertPermanenteInputType();
			input.setUserID("RAAOPROD");
			input.setPassword(new DesEncrypter().decrypt("FdlJ3RtnzG4="));
			MatriculaI m = new MatriculaI();
			m.setMatriculaI("L-99792");
			input.setMatricula(m);
			input.setCodActo(Constants.ACTO_CONSULTA_CERTIDAO);
			input.setCodAcesso(chave);
			input.setDataInicio(init);
			input.setDataFim(end);
			in.setAOCertPermanenteInput(input);
			System.out.println("ola8");
			AOCertPermanenteOutputType output = service.opCertidaoPermanente(in).getAOCertPermanenteOutput();
			System.out.println("ola9");
			DataHandler dh =output.getCertidao();
			System.out.println("ola10");
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			System.out.println("ola11");
			dh.writeTo(baos);*/
			System.out.println("ola12");
			//return baos.toByteArray();
		} catch (Exception e) {
			e.printStackTrace();	
		}
	}
}
