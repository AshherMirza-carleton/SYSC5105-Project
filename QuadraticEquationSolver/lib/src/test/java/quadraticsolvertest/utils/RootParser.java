package quadraticsolvertest.utils;

public class RootParser {
    public record Root(RootType type, Double real, Double Imag) {}
    public enum RootType {
        /**
         * The quadratic equation has complex roots
         */
        COMPLEX_ROOTS,
        /**
         * The quadratic equation has real roots
         */
        REAL_ROOTS,
        /**
         * Parsing error
         */
        PARSE_ERROR
    }
    public RootParser() {
        /* Intentionally left empty */
    }

    public static Root Parse(String root_str) {
        Double x_real = 0.0;
        Double x_imag = 0.0;
        RootType x_type = RootType.PARSE_ERROR;

        String x_value_str = root_str.split("=")[1].trim();

        if(!x_value_str.contains("i")) { // Real Roots
            x_type = RootType.REAL_ROOTS;
            x_real = Double.parseDouble(x_value_str);            
        }
        else { // Complex Roots
            x_type = RootType.COMPLEX_ROOTS;
            if(x_value_str.equals("i")) { // "x = i"
                x_imag = 1.0;
            }
            else if(x_value_str.equals("-i")) { // "x = -i"
                x_imag = -1.0;
            }
            else if (x_value_str.contains("+")) { // "x = a + bi"
                
                String x_real_str = x_value_str.split("\\+")[0].trim();
                
                x_real = Double.parseDouble(x_real_str); // a

                String x_img_str = x_value_str.split("\\+")[1].trim().replace("i", "").trim(); // bi

                if(x_img_str.equals("")) { // i
                    x_imag = 1.0;
                }
                else if(x_value_str.equals("-")) { // -i
                    x_imag = -1.0;
                } 
                else {
                    x_imag = Double.parseDouble(x_img_str); // b
                }
            }
            else { // "x = bi"
                x_imag = Double.parseDouble(x_value_str.replace("i", "").trim());
            }
        }

        return new Root(x_type, x_real, x_imag);
    }
}
