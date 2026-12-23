class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<Car> list = new ArrayList<>();
        for(int i = 0; i < position.length; i++)
        {
            list.add(new Car(position[i], speed[i]));
        }
        Collections.sort(list, (Car a, Car b)->{
            return Integer.compare(b.pos, a.pos);
        });
        double prevTime = (double)(target-list.get(0).pos)/list.get(0).speed;
        int fleets = 1;
        for(int i = 1; i < list.size(); i++)
        {
            double timeTaken = (double)(target-list.get(i).pos)/list.get(i).speed;
            if(timeTaken > prevTime)
            {
                prevTime = timeTaken;
                fleets++;
            }
        }
        return fleets;
    }
}
class Car{
    int speed, pos;
    Car(int pos, int speed)
    {
        this.pos = pos;
        this.speed = speed;
    }
}