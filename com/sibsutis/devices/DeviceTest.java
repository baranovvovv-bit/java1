import com.sibsutis.devices.PersonalComputer;
import com.sibsutis.devices.Phone;
import com.sibsutis.devices.Device;

public class DeviceTest {
    public static void main(String[] args) {

        Device pc1 = new PersonalComputer(1, 50000, "192.168.1.100");
        Device pc2 = new PersonalComputer(2, 45000);
        Device phone1 = new Phone(3, 30000, "192.168.1.101");
        Device phone2 = new Phone(4, 25000);

        System.out.println("=== Информация об устройствах ===");
        System.out.println(pc1.sprint());
        System.out.println(pc2.sprint());
        System.out.println(phone1.sprint());
        System.out.println(phone2.sprint());

        System.out.println("\n=== Типы устройств ===");
        System.out.println("PC1 тип: " + pc1.getDeviceType());
        System.out.println("Phone1 тип: " + phone1.getDeviceType());

        System.out.println("\n=== Тестирование equals ===");
        Device pc3 = new PersonalComputer(1, 50000, "192.168.1.100");
        System.out.println("pc1.equals(pc3): " + pc1.equals(pc3));
        System.out.println("pc1.equals(phone1): " + pc1.equals(phone1));

        System.out.println("pc1 hashCode: " + pc1.hashCode());
        System.out.println("pc3 hashCode: " + pc3.hashCode());
    }
}
