package multipleChoiceQuestion;

enum Result{
	CORRECT,WRONG,NOT_ANSWERED
}
public class QuizProgram {
	public static void main(String[] args) {

        char[] correctAnswers = {'C', 'A', 'B', 'D'};

        if (args.length != 4) {
            System.out.println("Please provide 4 answers as arguments.");
            return;
        }

        int correctCount = 0;
        int wrongCount = 0;

        System.out.println("QUESTION SUBMITTED CORRECT RESULT");

        for (int i = 0; i < 4; i++) {
            try {
                char submitted = args[i].toUpperCase().charAt(0);
                Result result;

                if (submitted == 'X') {
                    result = Result.NOT_ANSWERED;
                } else if (submitted == correctAnswers[i]) {
                    result = Result.CORRECT;
                    correctCount++;
                } else {
                    result = Result.WRONG;
                    wrongCount++;
                }

                System.out.println((i + 1) + "        " + submitted + "         " +
                        correctAnswers[i] + "      " + result);

            } catch (Exception e) {
                System.out.println("Invalid answer format.");
            }
        }

        System.out.println("No. of correct answers: " + correctCount);
        System.out.println("No. of wrong answers: " + wrongCount);

        if (correctCount >= 2)
            System.out.println("The candidate passed.");
        else
            System.out.println("The candidate failed.");
    }
}
