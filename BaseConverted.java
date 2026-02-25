public class BaseConverted {
        private final double grad;
        
        public BaseConverted(double  gr) {
            this.grad = gr;
        }

        public double convert(boolean flag) {
            if (flag) {
                return grad + 273.15;
            } else {
                return grad * 1.8 + 32;
            }
        }
    }
