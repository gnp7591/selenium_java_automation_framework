using csharppractice;

public class TemperatureControllerTests
{
    [Fact]
    public void Alarm_ShouldActivate_WhenTemperatureIs90()
    {
        // Arrange
        var controller = new TestController();

        controller.Initialize();

        // Act
        controller.SetTemperature(90);

        var actualAlarm = controller.ReadAlarmOutput();

        // Assert
        Assert.True(actualAlarm);

        controller.Shutdown();
    }
}