public class App {
    public static void main(String[] args) {
        var value1 = 9;
        var binary1 = Integer.toBinaryString(value1);
        System.out.printf("Primeiro numero da operaçao %s (representacao binaria %s)\n", value1, binary1);
        var value2 = 2;
        var binary2 = Integer.toBinaryString(value2);
        System.out.printf("Primeiro numero da operaçao %s (representacao binaria %s)\n", value2, binary2);
        //operador OR
        /*var result = value1 | value2;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf("%s | %s = %s\n", value1, value2, value1 | value2);
        System.out.printf("%s | %s = %s (representacao binaria %s)\n", value1, value2, result, binaryResult);*/
        //operador AND
        /*var result = value1 & value2;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf("%s & %s = %s\n", value1, value2, value1 & value2);
        System.out.printf("%s & %s = %s (representacao binaria %s)\n", value1, value2, result, binaryResult);*/
        //operador XOR
        /*var result = value1 ^ value2;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf("%s ^ %s = %s\n", value1, value2, value1 ^ value2);
        System.out.printf("%s ^ %s = %s (representacao binaria %s)\n", value1, value2, result, binaryResult);*/
        //operador COMPLEMENT
        /*var result = ~value1;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf("~%s = %s\n", value1, result);
        System.out.printf("~%s = %s (representacao binaria %s)\n", value1, result, binaryResult);*/
        //SHIFT OPERATORS
        //right
        /*var result = value1 << value2;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf("%s << %s = %s\n", value1, value2, value1 << value2);
        System.out.printf("%s << %s = %s (representacao binaria %s)\n", value1, value2, result, binaryResult);*/
        //left
        /*var result = value1 >> value2;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf("%s >> %s = %s\n", value1, value2, value1 >> value2);
        System.out.printf("%s >> %s = %s (representacao binaria %s)\n", value1, value2, result, binaryResult);*/
        //UNSIGNED LEFT SHIFT OPERATOR //<<< UNSIGNED RIGHT SHIFT que tem a mesma opração.
        var result = value1 >>> value2;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf("%s >>> %s = %s\n", value1, value2, value1 >>> value2);
        System.out.printf("%s >>> %s = %s (representacao binaria %s)\n", value1, value2, result, binaryResult);
    }
}