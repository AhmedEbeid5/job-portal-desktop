package com.jobportal.desktop.config;

import com.jobportal.desktop.auth.controller.AuthController;
import com.jobportal.desktop.user.controller.admin.AdminCompaniesController;
import com.jobportal.desktop.user.controller.admin.AdminContactsController;
import com.jobportal.desktop.user.controller.admin.FindUserController;
import com.jobportal.desktop.user.controller.seeker.MyApplicationController;

public final class ControllerFactory {
    public static Object create(Class<?> type, AppContext ctx) {
        // instanceof will be wrong if there is sub-classes
        if (type == AdminCompaniesController.class)
            return new AdminCompaniesController(ctx.admin());
        if (type == MyApplicationController.class)
            return new MyApplicationController(ctx.jobApplicationDataSource());
        if (type == AdminContactsController.class)
            return new AdminContactsController(ctx.contactRepository());
        if (type == AuthController.class)
            return new AuthController(ctx.authRepository());
        if (type == FindUserController.class)
            return new FindUserController(ctx.admin());

        return noArg(type);   // controllers that need nothing
    }

    private static Object noArg(Class<?> type) {
        try { return type.getDeclaredConstructor().newInstance(); }
        catch (ReflectiveOperationException e) {
            throw new IllegalStateException("No usable constructor for " + type.getName(), e);
        }
    }
}