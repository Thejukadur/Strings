package InnerClass;

public class Son {
	private String sonName;

	public Son(String sonName) {
		super();
		this.sonName = sonName;
	}
	public class Mother {
		private String motherName;

		public Mother(String motherName) {
			super();
			this.motherName = motherName;
		}
		void relation() {
			System.out.println(sonName + " is the son of " + motherName);
		}
		
	}

}
