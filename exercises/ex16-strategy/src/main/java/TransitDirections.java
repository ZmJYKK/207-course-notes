/** Generates public-transit directions to a destination. */
public class TransitDirections implements DirectionGenerator {

  @Override
  public String getDirections(String destination) {
    return "Take transit to " + destination;
  }
}
