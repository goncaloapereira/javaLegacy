/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pt.mj.igfej.auto.services.soa;

import application.properties.AppProperties;
import pt.mj.igfej.schemas.data.cabecalho.CabecalhoTipo;
import pt.mj.igfej.schemas.data.cabecalho.DeTipo;
import pt.mj.igfej.schemas.data.cabecalho.IpTipo;
import pt.mj.igfej.schemas.data.cabecalho.UtilizadorTipo;
import pt.mj.igfej.services.soa.security.UsernameTokenSoapHeader.UsernameTokenBean;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class SoaServicesCredentials {

    public final static UsernameTokenBean USERNAME_TOKEN;
    public final static CabecalhoTipo CABECALHO;

    static {

        USERNAME_TOKEN = new UsernameTokenBean(
                AppProperties.getInstance().getProperty("services.soa.security.usernametoken.user"),
                AppProperties.getInstance().getProperty("services.soa.security.usernametoken.pwd"));

        CABECALHO = new CabecalhoTipo(
                new UtilizadorTipo(
                        AppProperties.getInstance().getProperty("services.soa.origin.app"),
                        AppProperties.getInstance().getProperty("services.soa.security.usernametoken.user"),
                        null),
                new DeTipo(AppProperties.getInstance().getProperty("services.soa.origin.app"),
                        AppProperties.getInstance().getProperty("services.soa.origin.service"),
                        AppProperties.getInstance().getProperty("services.soa.origin.department"),
                        null,
                        new IpTipo(AppProperties.getInstance().getProperty("services.soa.origin.ipv4"), null)),
                null);

    }

    public enum Services {

        VALIDA_CREDENCIAL(AppProperties.getInstance().getProperty("services.soa.validacredencial.endpoint"));

        public final String endpoint;

        private Services(final String endpoint) {
            this.endpoint = endpoint;
        }
    }

}
