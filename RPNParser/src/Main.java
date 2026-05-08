
import java.util.Scanner;

public class Main
{
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		RPNParser parser = new RPNParser();

		System.out.println("RPNParser | Use spaces to seperate tokens | Type 'exit' to quit\n");

		try
		{
			while (true)
			{
				System.out.print("_$ ");
				String input = scanner.nextLine();
				if (input.equals("exit")) {
					System.out.println("SHUTDOWN!");
					scanner.close();
					System.exit(0);
				}
				int output = parser.parse(input);

				System.out.printf(">> '%d';\n", output);
			}
		}
		catch (Exception e)
		{
			scanner.close();
			e.printStackTrace();
		}
	}
}
