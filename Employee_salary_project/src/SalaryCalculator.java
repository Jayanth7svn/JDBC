public class SalaryCalculator{
    public static double calculateHRA(double basic){
        return basic*0.20;
    }
    public static double calculateDA(double basic){
        return basic*0.10;
    }
    public static double calculatePF(double basic){
        return basic*0.12;
    }
    public static double calculateGross(double basic){
        return basic+calculateHRA(basic)+calculateDA(basic);
    }
    public static double calculateNet(double basic){
        return calculateGross(basic)-calculatePF(basic);
    }
}