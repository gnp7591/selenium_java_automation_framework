namespace CSharpPractice.Tests;

public class UnitTest1
{
    [Fact]
    public void Test1()
    {
        int[] a = {1, 2, 3, 4, 5};

        for(int i = 0; i < a.Length; i++)
        {
            Assert.Equal(i + 1, a[i]);
        }
        Console.WriteLine("Test1 passed");


    }
}
