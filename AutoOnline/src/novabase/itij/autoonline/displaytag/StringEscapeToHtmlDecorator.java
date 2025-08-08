/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.displaytag;

import javax.servlet.jsp.PageContext;
import org.apache.commons.lang.StringEscapeUtils;
import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class StringEscapeToHtmlDecorator implements DisplaytagColumnDecorator {

    @Override
    public Object decorate(Object o, PageContext pc, MediaTypeEnum mte) throws DecoratorException {
        return StringEscapeUtils.escapeHtml((String) o);
    }

}
