package com.jobportal.desktop.config;

import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.user.controller.admin.AdminCompaniesController;
import com.jobportal.desktop.user.controller.admin.AdminContactsController;
import com.jobportal.desktop.user.controller.seeker.MyApplicationController;

public final class ControllerFactory {
    public static Object create(String screen, Class<?> type, AppContext ctx) {
        return switch (screen) {
            case Screens.ADMIN_COMPANIES,
                 Screens.ADMIN_COMPANY_INFO,
                 Screens.ADMIN_CREATE_COMPANY,
                 Screens.ADMIN_EDIT_COMPANY -> new AdminCompaniesController(ctx.admin());
            case Screens.MY_APPLICATIONS -> new MyApplicationController(ctx.jobApplicationDataSource());
           // case Screens.SEEKER_SAVED      -> new SavedJobsController(ctx.savedJobDataSource());
            case Screens.ADMIN_MESSAGES_INBOX,
                 Screens.ADMIN_MESSAGES -> new AdminContactsController(ctx.contactRepository());
            default -> noArg(type);   // screens/dialogs that need nothing
        };
    }

    private static Object noArg(Class<?> type) {
        try { return type.getDeclaredConstructor().newInstance(); }
        catch (ReflectiveOperationException e) {
            throw new IllegalStateException("No usable constructor for " + type.getName(), e);
        }
    }
}