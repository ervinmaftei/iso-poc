package com.endava.xelerator.service;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.StringWriter;
import java.nio.file.Path;
import java.util.Map;

@Slf4j
public class TemplateService {

    /**
     * Processes a FreeMarker template file with the given data model and returns the rendered output.
     *
     * @param templatePath absolute path to the .ftl file
     * @param dataModel    the data model to inject into the template
     * @return rendered template output
     */
    public String processTemplate(Path templatePath, Map<String, Object> dataModel)
            throws IOException, TemplateException {
        Configuration cfg = new Configuration(Configuration.VERSION_2_3_33);
        cfg.setDirectoryForTemplateLoading(templatePath.getParent().toFile());
        cfg.setDefaultEncoding("UTF-8");

        Template template = cfg.getTemplate(templatePath.getFileName().toString());

        StringWriter writer = new StringWriter();
        template.process(dataModel, writer);

        String result = writer.toString();
        log.debug("Processed template {} -> {} chars output", templatePath.getFileName(), result.length());
        return result;
    }
}
