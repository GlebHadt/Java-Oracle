import java.util.Scanner;

enum RequestStatus {
    NEW, IN_PROGRESS, DONE
}

class InvalidStatusException extends Exception {
    InvalidStatusException(String message) {
        super(message);
    }
}

class Request {
    private RequestStatus status = RequestStatus.NEW;

    RequestStatus getStatus() {
        return status;
    }

    void changeStatus(RequestStatus target) throws InvalidStatusException {
        boolean valid = (status == RequestStatus.NEW && target == RequestStatus.IN_PROGRESS)
                || (status == RequestStatus.IN_PROGRESS && target == RequestStatus.DONE);
        if (!valid) {
            throw new InvalidStatusException("Invalid transition");
        }
        status = target;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Request request = new Request();

        for (int i = 0; i < n; i++) {
            String cmd = in.next();
            RequestStatus target = cmd.equals("START") ? RequestStatus.IN_PROGRESS : RequestStatus.DONE;
            try {
                request.changeStatus(target);
                System.out.println(request.getStatus());
            } catch (InvalidStatusException e) {
                System.out.println("ERROR " + request.getStatus());
            }
        }
    }
}
