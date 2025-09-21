package Spring.Boot;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class ProductionProfile implements SystemProfile{

    @Override
    public String getProfile(){

        return "Current profile is dev";
    }
}
