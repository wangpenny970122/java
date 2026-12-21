package tw.pinhan.javaproject.array;

public class TestDimArraySortEx1 {

	public static void main(String[] args) {
		int [] data = {5,12,7,9,26};
		
		for(int i=0;i<data.length-1;i++) {
			for(int j=i+1;j<data.length;j++) {
				if(data[i]<data[j]) {
					int temp = data[i];
					data[i] = data[j];
					data[j] = temp;
			}
			}
		}
		for(int k=0;k<data.length;k++) {
			System.out.println("data["+k+"]="+data[k]);
		}

	}

}
