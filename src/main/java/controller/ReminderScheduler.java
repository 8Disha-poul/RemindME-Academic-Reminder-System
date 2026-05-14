package controller;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import dao.ReminderDAO;
import dao.StudentTaskDAO;
import model.Reminder;
import util.EmailUtility;

import java.sql.Timestamp;
import java.util.List;

@WebListener
public class ReminderScheduler implements ServletContextListener {

    private Thread thread;
    private boolean running = true;

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        thread = new Thread(() -> {

            while(running) {
                try {
                    System.out.println("⏰ Checking reminders...");

                    ReminderDAO dao = new ReminderDAO();
                    
                    StudentTaskDAO studtaskdao=new StudentTaskDAO();
                  
                    
                    List<Reminder> list = dao.getPendingReminders();
                    System.out.println("Reminders size: " + list.size());

                    for(Reminder r : list) {
                    	
                    	Timestamp now = new Timestamp(System.currentTimeMillis());

                    	if(now.after(r.getDeadline())) {

                    	    
                    		studtaskdao.markMissed(r.getTaskId(), r.getStudId());

                    	    
                    	    dao.stopReminder(r.getTaskId(), r.getStudId());

                    	    continue;
                    	}

                    	String message =
                    			"<h2 style='color:#6a5acd;'>Task Reminder</h2>" +

                                "<p>You have a pending <b>" + r.getTaskType() + "</b></p>" +

                                "<p><b>Subject:</b> " + r.getSubjectName() + "</p>" +

                                "<br>" +

                                "<a href='http://localhost:8080/ReminderSystem/MarkDoneServlet?taskId="
                                 + r.getTaskId() + "&studId=" + r.getStudId() + "' " +

                                "style='background:#7b68ee;color:white;padding:10px 20px;"
                                + "text-decoration:none;border-radius:8px;'>"

                                + "Mark as Done</a>";

                        EmailUtility.sendEmail(
                            r.getEmail(),
                            "Task Reminder",
                            message
                        );

                        dao.updateReminderTime(r.getRemId());
                    }

                   // Thread.sleep(3600000); // 1 hour
                    Thread.sleep(60000); // 60 sec

                } catch(Exception e) {
                    e.printStackTrace();
                }
            }

        });

        thread.start();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        running = false;
        thread.interrupt();
    }
}