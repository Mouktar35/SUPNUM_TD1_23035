package td1_SOA.demo.soap;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@EnableWs
@Configuration
public class ServerSoapConfig {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(org.springframework.context.ApplicationContext context) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "server")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema serverSchema) {
        DefaultWsdl11Definition wsdl = new DefaultWsdl11Definition();
        wsdl.setPortTypeName("ServerPort");
        wsdl.setLocationUri("/ws");
        wsdl.setTargetNamespace("http://td1_SOA.com/server");
        wsdl.setSchema(serverSchema);
        return wsdl;
    }

    @Bean
    public XsdSchema serverSchema() {
        return new SimpleXsdSchema(new ClassPathResource("server.xsd"));
    }

    // Jaxb marshaller pour (un)marshall des classes JAXB dans le package "td1_SOA.demo.soap.gen"
    @Bean
    public Jaxb2Marshaller jaxb2Marshaller() {
        Jaxb2Marshaller m = new Jaxb2Marshaller();
        m.setContextPath("td1_SOA.demo.soap.gen");
        return m;
    }
}

