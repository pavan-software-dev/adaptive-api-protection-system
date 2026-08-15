//package adaptive_protection.stream;
//
//import org.springframework.stereotype.Service;
//import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
//
//import java.io.IOException;
//import java.util.List;
//import java.util.concurrent.CopyOnWriteArrayList;
//
//@Service
//public class DashboardStreamService {
//
//    private final List<SseEmitter> emitters =
//            new CopyOnWriteArrayList<>();
//
//    public SseEmitter connect() {
//
//        SseEmitter emitter = new SseEmitter(0L);
//
//        emitters.add(emitter);
//
//        emitter.onCompletion(() ->
//                emitters.remove(emitter));
//
//        emitter.onTimeout(() ->
//                emitters.remove(emitter));
//
//        emitter.onError(error ->
//                emitters.remove(emitter));
//
//        return emitter;
//    }
//
//    public void broadcast(Object data) {
//
//        for (SseEmitter emitter : emitters) {
//
//            try {
//
//                emitter.send(
//                        SseEmitter.event()
//                                .name("dashboard-update")
//                                .data(data)
//                );
//
//            } catch (IOException e) {
//
//                emitter.complete();
//
//                emitters.remove(emitter);
//            }
//        }
//    }
//}
package adaptive_protection.stream;

import adaptive_protection.dashboard.DashboardService;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class DashboardStreamService {

    private final List<SseEmitter> emitters =
            new CopyOnWriteArrayList<>();

    private final DashboardService dashboardService;

    public DashboardStreamService(
            DashboardService dashboardService) {

        this.dashboardService = dashboardService;
    }

    public SseEmitter connect() {

        SseEmitter emitter = new SseEmitter(0L);

        emitters.add(emitter);

        emitter.onCompletion(() ->
                emitters.remove(emitter));

        emitter.onTimeout(() ->
                emitters.remove(emitter));

        emitter.onError(error ->
                emitters.remove(emitter));

        // Send the current dashboard state immediately
        try {

            emitter.send(
                    SseEmitter.event()
                            .name("dashboard-update")
                            .data(dashboardService.getState())
            );

        } catch (IOException e) {

            emitter.complete();
            emitters.remove(emitter);

        }

        return emitter;
    }

    public void broadcast(Object data) {

        for (SseEmitter emitter : emitters) {

            try {

                emitter.send(
                        SseEmitter.event()
                                .name("dashboard-update")
                                .data(data)
                );

            } catch (IOException e) {

                emitter.complete();
                emitters.remove(emitter);

            }
        }
    }
}