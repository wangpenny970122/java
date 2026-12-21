package tw.pinhan.javaproject.array;

public class Text2DimArryEx1 {

	public static void main(String[] args) {
		int[] a=new int[3];
		int[] b=new int[3];
		a[0]=1;
		a[1]=2;
		a[2]=3;
		
		b[0]=4;
		b[1]=5;
		b[2]=6;
		
		int [][] data = new int [2][3];
		
		//a
		data[0][0]=1;
		data[0][1]=2;
		data[0][2]=3;
		
		//b
		data[1][0]=4;
		data[1][1]=5;
		data[1][2]=6;
		
		for(int i=0;i<data.length;i++) {
			for(int j=0;j<data[i].length;j++) {
				System.out.println("data["+i+"]["+j+"]="+data[i][j]);
			}
		}
		
		for(int[] value: data) {
			for(int result: value){
				System.out.println("result="+result);
			}
		}
	}

}
