package quadraticsolvertest.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RootHelper {
    private static final Double TOLERANCE = 1.0e-8;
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
    public RootHelper() {
        /* Intentionally left empty */
    }

    private static Root Parse(String root_str) {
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

    public static void VerifyRoots(Double a, Double b, Double c, String output) {
        Double determinant = b*b - (4* a*c);
        String[] lines = output.split("\\R");

        if (determinant >= 0) { // Real Roots
            Root x1, x2;
            x1 = Parse(lines[0]);
            
            /* Check if x1 == x2 */
            if (lines.length > 1) {
                x2 = Parse(lines[1]);
            }
            else {
                x2 = x1; // Same repeated roots
            }

            assertEquals(RootType.REAL_ROOTS, x1.type());
            assertEquals(RootType.REAL_ROOTS, x2.type());
            assertEquals((-1*b), a*(x1.real() + x2.real()), TOLERANCE);
            assertEquals(c, a*(x1.real() * x2.real()), TOLERANCE);
        }
        else if(determinant < 0) { // Complex Roots
            Root x1 = Parse(lines[0]); // root 1

            /* Other root is a complex conjugate */
            Root x2 = new Root(x1.type(), x1.real(), -1*x1.Imag());

            assertEquals(RootType.COMPLEX_ROOTS, x1.type());
            assertEquals(RootType.COMPLEX_ROOTS, x2.type());

            assertEquals((-1 * (b)), (2*a) * x1.real(), TOLERANCE);
            assertEquals((c), a * (Math.pow(x1.real(), 2) + Math.pow(x1.Imag(), 2)), TOLERANCE);                
        }
    }
}
