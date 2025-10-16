package co.edu.uco.parametersservice.catalog;
import java.util.HashMap; 

import java.util.Map;

public class ParameterCatalog{
    private static Map<String, Parameter> parameters = new HashMap<>();
    
    static {
        parameters.put("FechaDefectoMaxima",new Parameter("FechaDefectoMaxima", "2024-12-31"));
        parameters.put("correoAdministrador", new Parameter("correoAdministrador", "admin@uco.net.co"));
        parameters.put("numeroMaximoReintentosEnvioCorreo", new Parameter("numeroMaximoReintentosEnvioCorreo", "8"));
        
    }
    
    public static Parameter getParameterValue(String key) {
	    return parameters.get(key);
	}
    public static void synchronizeParameter(Parameter parameter) {
        parameters.put(parameter.getKey(), parameter);
    }
    
    public static void removeParameter(Parameter parameter) {
        parameters.remove(parameter.getKey());
    }

    public static Map<String,Parameter> getAllParameters(){
        return parameters;
    }
    
    
}
