package Spring.Boot;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevProfile implements SystemProfile{

    @Override
    public String getProfile(){

        return "Current profile is dev";
    }
}
