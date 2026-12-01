package tt;

/**
 * The main entry point for this Tandem Tales agent. This class includes the
 * {@link #main(String[]) main method} to launch the agent factory.
 */
public class RandomAgentMain {
	
	/** The name of this agent */
	public static final String NAME = "Tandem Tales Random Agent (Java)";
	
	/** The version number of this agent */
	public static final String VERSION = "1.0.0";
	
	/** The authors of this agent */
	public static final String AUTHORS = "Stephen G. Ware";
	
	/** The full title of this agent */
	public static final String TITLE = NAME + " v" + VERSION + " by " + AUTHORS;
	
	/**
	 * Create and run a {@link RandomAgentFactory}.
	 * 
	 * @param args ignored
	 * @throws Exception if a problem occurs during the factory setup or while
	 * it is running
	 */
	public static void main(String[] args) throws Exception {
		System.out.println(TITLE);
		try(RandomAgentFactory factory = new RandomAgentFactory()) {
			factory.call();
		}
	}
	
	private RandomAgentMain() {
		// This object cannot be instantiated.
	}
}