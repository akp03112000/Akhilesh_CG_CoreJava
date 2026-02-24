package M1_Future_Logistics_Revision;

public class Utility {
	// Validate transportId
    public boolean validateTransportId(String transportId) {

        if (!transportId.matches("RTS\\d{3}[A-Z]")) {
            System.out.println("Transport id " + transportId + " is invalid");
            System.out.println("Please provide a valid record");
            return false;
        }
        return true;
    }

    // Parse input and return object
    public GoodsTransport parseDetails(String input) {

        String data[] = input.split(":");

        String id = data[0];
        String date = data[1];
        int rating = Integer.parseInt(data[2]);
        String type = data[3];

        if (!validateTransportId(id))
            return null;

        if (type.equalsIgnoreCase("BrickTransport")) {

            return new BrickTransport(
                    id, date, rating,
                    Float.parseFloat(data[4]),
                    Integer.parseInt(data[5]),
                    Float.parseFloat(data[6]));
        } else {

            return new TimberTransport(
                    id, date, rating,
                    Float.parseFloat(data[4]),
                    Float.parseFloat(data[5]),
                    data[6],
                    Float.parseFloat(data[7]));
        }
    }

    // Identify object type
    public String findObjectType(GoodsTransport gt) {

        if (gt instanceof TimberTransport)
            return "TimberTransport";
        else
            return "BrickTransport";
    }

}
