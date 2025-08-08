/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pt.mj.igfej.auto.security;

import java.io.IOException;
import java.net.URI;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import static novabase.itij.autoonline.utils.AppUtils.Chars.UTF_8;
import static novabase.itij.autoonline.utils.AppUtils.Internationalization.LOCALE_PT;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class HTTPHeaderSecurityFilter implements Filter {

    //HTTP Tag Key
    private final static String HSTS_HEADER_KEY = "Strict-Transport-Security";
    private final static String X_FRAME_OPTIONS_KEY = "X-Frame-Options";
    private final static String X_XXS_PROTECTION_KEY = "X-XSS-Protection";
    private final static String X_CONTENT_TYPE_OPTIONS_KEY = "X-Content-Type-Options";
    private final static String CONTENT_SECURITY_POLICY_KEY = "Content-Security-Policy";
    // cache
    private final static String CACHE_CONTROL_KEY = "Cache-Control"; // http 1.1
    private final static String PRAGMA_KEY = "Pragma"; // http 1.0
    private final static String EXPIRES_KEY = "Expires"; //proxies

    //HTTP Tag Value
    private final static String HSTS_HEADER_VALUE = "max-age=31536000; includeSubDomains";
    private final static String X_FRAME_OPTIONS_VALUE = "DENY";
    private final static String X_XXS_PROTECTION_VALUE = "1; mode=block";
    private final static String X_CONTENT_TYPE_OPTIONS_VALUE = "nosniff";
    private final static String CACHE_CONTROL_VALUE = "no-cache, no-store, must-revalidate";
    private final static String PRAGMA_VALUE = "no-cache"; // http 1.0
    private final static String EXPIRES_VALUE = "0"; //proxies

    private final static Logger LOG = Logger.getLogger(HTTPHeaderSecurityFilter.class);

    private FilterConfig filterConfig;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        this.filterConfig = filterConfig;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        final HttpServletResponse resp = (HttpServletResponse) response;
        final HttpServletRequest req = (HttpServletRequest) request;

        resp.setCharacterEncoding(UTF_8.displayName(LOCALE_PT));
        req.setCharacterEncoding(UTF_8.displayName(LOCALE_PT));

        try {

            if (request.isSecure()) {

                resp.addHeader(HSTS_HEADER_KEY, HSTS_HEADER_VALUE);

                addCacheHeader(req, resp);

            }

            resp.addHeader(X_FRAME_OPTIONS_KEY, X_FRAME_OPTIONS_VALUE);
            resp.addHeader(X_XXS_PROTECTION_KEY, X_XXS_PROTECTION_VALUE);
            resp.addHeader(X_CONTENT_TYPE_OPTIONS_KEY, X_CONTENT_TYPE_OPTIONS_VALUE);

            // content security policy
            URI uri = new URI(request.getScheme(), null, request.getServerName(), request.getServerPort(), req.getContextPath(), null, null);
            resp.addHeader(CONTENT_SECURITY_POLICY_KEY, "script-src 'self' " + uri + " https://www.google.com https://www.gstatic.com https://analytics.mj.pt" + " 'unsafe-inline' 'unsafe-eval'");

        } catch (Exception ex) {
            LOG.error("", ex);
        }

        chain.doFilter(request, response);

    }

    private void addCacheHeader(final HttpServletRequest request, final HttpServletResponse response) {

        /*
         Iterator<Entry<String, String[]>> it = request.getParameterMap().entrySet().iterator();
         while (it.hasNext()) {
         System.out.println(it.next().getKey() + " : " + Arrays.toString(it.next().getValue()) + " - " + it.next().toString());
         }
         */
        if (!"download".equals(request.getParameter("action"))) {
            // cache control makes sense on https
            response.addHeader(CACHE_CONTROL_KEY, CACHE_CONTROL_VALUE);
            response.addHeader(PRAGMA_KEY, PRAGMA_VALUE);
            response.addHeader(EXPIRES_KEY, EXPIRES_VALUE);
        }

    }

    @Override
    public void destroy() {
        filterConfig = null;
    }

}
