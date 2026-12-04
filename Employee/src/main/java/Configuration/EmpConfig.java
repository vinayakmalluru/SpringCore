package Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan("Controller")
@EnableWebMvc
public class EmpConfig {
	@Bean
	public InternalResourceViewResolver resolve() {
		InternalResourceViewResolver re=new InternalResourceViewResolver();
				re.setPrefix("/WEB-INF/view/");
				re.setSuffix(".jsp");
				return re;
	}
}
