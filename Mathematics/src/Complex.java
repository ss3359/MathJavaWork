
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
		else
			theta=Math.atan2(z.img, z.real); 
		
		return new Complex(r*Math.cos(theta),r*Math.sin(theta));
	}

	public Complex exp(double omega)
	{
		return new Complex(Math.cos(omega), Math.sin(omega)); 
	}
	public Complex[] dft(Complex numbers[])
	{
		int size = numbers.length; 
		Complex result[] = new Complex[size];
		
		for(int k=0; k<size; k++)
		{
			Complex sum_result = new Complex(0.0,0.0);
			for(int n=0; n<size; n++)
			{
				double angle = -2.0 * Math.PI * ((double) k * n / size);
				Complex exp_result = exp(angle);
				Complex mul_result = mul(numbers[n],exp_result);
				sum_result =add(sum_result, mul_result); 
			}
			result[k] = sum_result;
		}
		return result; 
	}
	
	public Complex[] fft(Complex numbers[])
	{
		int size = numbers.length; 
		Complex result[] = new Complex[size]; 
		Complex even_id[] = new Complex[size/2], odd_id[] = new Complex[size/2]; 
		for(int i=0; i<size; i++)
		{
			if(i%2 ==0)
				even_id[i] = numbers[i]; 
			else
				odd_id[i] = numbers[i]; 
		}
		Complex even_dft[] = dft(even_id); 
		Complex odd_dft[] =dft(odd_id); 
		
		for(int k =0; k<size; k++)
		{
			Complex twid_factor = exp(-2*Math.PI*k/size);
			Complex term2 = mul(twid_factor,odd_dft[k]); 
			result[k] = add(even_dft[k], term2);
		}
		
		return result;
	}
	public static void main(String args[])
	{
		Complex z1 = new Complex(1,0); 
		Complex z2 = new Complex(-1,0); 
		Complex z3 = new Complex(1,0); 
		Complex z4 = new Complex(-1,0);
		
		Complex z_nums[]= {z1,z2,z3,z4}; 
		
		System.out.println("Original Array"); 
		for(int i=0; i<z_nums.length; i++)
		{
			System.out.println(z_nums[i].real+"+" + z_nums[i].img+"i"); 
		}
		
		System.out.println(); 
		System.out.println("Fast Fourier Transform"); 
		Complex result[] = z1.dft(z_nums); 
		for(int i=0; i<result.length; i++)
		{
			System.out.println(result[i].real+"+" + result[i].img+"i"); 
		}
	}
	
}

