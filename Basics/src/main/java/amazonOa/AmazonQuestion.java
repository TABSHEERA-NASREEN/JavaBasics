package amazonOa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class AmazonQuestion{

    public static long getMininmumValue(List<Integer> power, int armor) {
        long totalLoss=0;
        long maxDamageRound=0;
        for(int p: power){
            totalLoss+= p;
            maxDamageRound = Math.max(maxDamageRound,p);
        }
        long effectiveDamage = totalLoss - Math.min(maxDamageRound,armor)+1;

        return Math.max(effectiveDamage,1);

    }

    public static long getMaxThroughput(List<Integer> host_throughput ){
        int n = host_throughput.size();
        long ans=0;
        Collections.sort(host_throughput);
        while(host_throughput.size()>=3){
            host_throughput.remove(host_throughput.size()-1);
            ans+=host_throughput.remove(host_throughput.size()-1);
            host_throughput.remove(0);
        }
        return ans;
    }

    public static void main(String[] args) {
        List<Integer> power = new ArrayList<>();
        power.addAll(Arrays.asList(1,2,6,7));
        int armor = 5;
        System.out.println(getMininmumValue(power,armor));
        List<Integer> host_throughput = new ArrayList<>();
        host_throughput.addAll(Arrays.asList(4,6,3,5,4,5));
        System.out.println(getMaxThroughput(host_throughput));
        List<Integer> host_throughput2 = new ArrayList<>();
        host_throughput2.addAll(Arrays.asList(2,3,4,3,4));
        System.out.println(getMaxThroughput(host_throughput2));
    }
}
