package tt;

import edu.uky.cs.nil.tt.ClientFactory;

/**
 * A factory that continuously creates {@link RandomAgent}s as needed.
 */
public class RandomAgentFactory extends ClientFactory {
		
	@Override
	public String toString() {
		return "Random Agent Factory";
	}
	
	@Override
	protected void onStart() throws Exception {
		System.out.println(this + " has started.");
	}
	
	@Override
	protected RandomAgent create() {
		return new RandomAgent();
	}
	
	@Override
	protected void onClose() throws Exception {
		System.out.println(this + " has been closed.");
	}
	
	@Override
	protected void onStop() throws Exception {
		System.out.println(this + " has stopped.");
	}
}