
import java.util.*; 
import java.math.*;


public class Complex {
	
	private double real, img;
	public Complex(double a, double b)
	{
		real=a; 
		img=b; 
	}
	public Complex add(Complex z, Complex w)
	{
		return new Complex(z.real+w.real, z.img+w.img); 
	}
	public Complex diff(Complex z, Complex w)
	{
		return new Complex(z.real-w.real, z.img-w.img); 
	}
	
	public Complex mul(Complex z,Complex w)
	{
		return new Complex(z.real*w.real-z.img*w.img, z.real*w.img+z.img*w.real); 
	}
	public Complex polar(Complex z)
	{
		double r = Math.sqrt(z.real*z.real + z.img*z.img); 
		double theta; 
		if(z.real<=0.00001)
			theta=0.0;
		theta= Math.atan(z.img/z.real); 
		
		return new Complex(r*Math.cos(theta),r*Math.sin(theta));
	}

	public Complex exp(double omega)
	{
		return new Complex(Math.cos(omega), Math.sin(omega)); 
	}
	public Complex[] fft(Complex numbers[])
	{
		int size = numbers.length; 
		Complex result[] = new Complex[size];
		
		for(int k=0; k<size; k++)
		{
			Complex sum_result = new Complex(0.0,0.0);
			for(int n=0; n<size; n++)
			{
				Complex exp_result = exp(-2.0*Math.PI*(k*n/size));
				Complex mul_result = mul(numbers[n],exp_result);
				sum_result =add(sum_result, mul_result); 
			}
			result[k] = sum_result;
		}
		return result; 
	}
	public static void main(String args[])
	{
		Complex z1 = new Complex(1,1); 
		Complex z2 = new Complex(2,1); 
		Complex z3 = new Complex(1,2); 
		Complex z4 = new Complex(2,0);
		
		Complex z_nums[]= {z1,z2,z3,z4}; 
		
		System.out.println("Original Array"); 
		for(int i=0; i<z_nums.length; i++)
		{
			System.out.println(z_nums[i].real+"+" + z_nums[i].img+"i"); 
		}
		
		System.out.println(); 
		System.out.println("Fast Fourier Transform"); 
		Complex result[] = z1.fft(z_nums); 
		for(int i=0; i<result.length; i++)
		{
			System.out.println(result[i].real+"+" + result[i].img+"i"); 
		}
	}
	
}

