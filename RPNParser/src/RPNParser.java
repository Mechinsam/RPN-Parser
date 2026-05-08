
import java.util.Stack;

public class RPNParser
{
	private final Stack<Integer> nCache;
	private final String numbers = "0123456789";

	public RPNParser()
	{
		this.nCache = new Stack<>();
	}

	public int parse(String stream)
	{
		String[] lines = stream.split(" ");
		for (String token : lines)
		{
			if (numbers.contains(token))
			{
				int number = Integer.parseInt(token);
				nCache.push(number);
			}
			else
			{
				switch (token)
				{
					case "+" ->
					{
						int b = nCache.pop();
						int a = nCache.pop();

						nCache.push(a+b);
					}
					case "-" ->
					{
						int b = nCache.pop();
						int a = nCache.pop();

						nCache.push(a-b);
					}
					case "*" ->
					{
						int b = nCache.pop();
						int a = nCache.pop();

						nCache.push(a*b);
					}
					case "/" ->
					{
						int b = nCache.pop();
						int a = nCache.pop();

						nCache.push(a/b);
					}
				}
			}
		}
		return nCache.peek();
	}
}
