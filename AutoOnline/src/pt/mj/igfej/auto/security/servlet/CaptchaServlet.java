/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pt.mj.igfej.auto.security.servlet;

import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import nl.captcha.Captcha;
import static nl.captcha.Captcha.NAME;
import nl.captcha.backgrounds.GradiatedBackgroundProducer;
import nl.captcha.noise.CurvedLineNoiseProducer;
import nl.captcha.servlet.CaptchaServletUtil;
import nl.captcha.servlet.SimpleCaptchaServlet;
import nl.captcha.text.renderer.ColoredEdgesWordRenderer;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class CaptchaServlet extends SimpleCaptchaServlet {
    
    private static final long serialVersionUID = 6858506258032511617L;

    private static int _width = 200;
    private static int _height = 50;

    private static final List<Color> COLORS = new ArrayList<Color>(1);
    private static final List<Font> FONTS = new ArrayList<Font>(3);    

    static {
        COLORS.add(Color.BLACK);

        FONTS.add(new Font("Geneva", Font.ITALIC, 48));
        FONTS.add(new Font("Courier", Font.BOLD, 48));
        FONTS.add(new Font("Arial", Font.BOLD, 48));
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        if (getInitParameter("captcha-height") != null) {
            _height = Integer.valueOf(getInitParameter("captcha-height"));
        }

        if (getInitParameter("captcha-width") != null) {
            _width = Integer.valueOf(getInitParameter("captcha-width"));
        }
    }

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        final Captcha captcha = new Captcha.Builder(_width, _height)
                .addText(new ColoredEdgesWordRenderer(COLORS, FONTS,0.3f))//new DefaultWordRenderer(COLORS, FONTS))
                .gimp(//new FishEyeGimpyRenderer()
                        /*new GimpyRenderer() {

                            @Override
                            public void gimp(BufferedImage image) {

                                final RippleFilter filter = new RippleFilter();
                                filter.setWaveType(RippleFilter.SINGLEFRAME);
                                filter.setXAmplitude(8.7f);
                                filter.setYAmplitude(1.7f);
                                filter.setXWavelength(15);
                                filter.setYWavelength(5);

                                filter.setEdgeAction(TransformFilter.RANDOMPIXELORDER);

                                applyFilter(image, filter);
                            }
                        }*/
                )
                .addNoise(new CurvedLineNoiseProducer(new Color(0, 139, 190), 3.0f))
                .addBackground(new GradiatedBackgroundProducer())
                .build();

        CaptchaServletUtil.writeImage(resp, captcha.getImage());

        req.getSession().setAttribute(NAME, captcha);

    }

}