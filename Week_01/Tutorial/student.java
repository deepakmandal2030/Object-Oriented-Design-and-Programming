package Tutorial;

	class student {
		String name = "Deepak";
		int age = 20;
		
		@Override 
		public String toString() {
			return "Name " + name + ", age " + age;
		}
		
		public static void main(String[] args) {
			student s1 = new student();
			System.out.println(s1);
		}
}