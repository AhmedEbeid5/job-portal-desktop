package com.jobportal.desktop.config;

import com.jobportal.desktop.auth.controller.AuthController;
import com.jobportal.desktop.user.controller.admin.AdminCompaniesController;
import com.jobportal.desktop.user.controller.admin.AdminContactsController;
import com.jobportal.desktop.user.controller.admin.FindUserController;
import com.jobportal.desktop.user.controller.employer.*;
import com.jobportal.desktop.user.controller.seeker.*;

public final class ControllerFactory {
    public static Object create(Class<?> type, AppContext ctx) {
        // instanceof will be wrong if there is sub-classes
        if (type == AdminCompaniesController.class)
            return new AdminCompaniesController(ctx.admin());
        if (type == MyApplicationController.class)
            return new MyApplicationController(ctx.jobApplications());
        if (type == AdminContactsController.class)
            return new AdminContactsController(ctx.contactRepository());
        if (type == AuthController.class)
            return new AuthController(ctx.authRepository());
        if (type == FindUserController.class)
            return new FindUserController(ctx.admin());
        if(type == SeekerHomeController.class)
            return new SeekerHomeController(ctx.getSeekerHomeRepository());
        if (type == FindJobController.class)
            return new FindJobController(ctx.getSeekerHomeRepository());
        if (type == JobDetailsController.class)
            return new JobDetailsController(ctx.getSeekerHomeRepository());
        if (type == ApplyToJobController.class)
            return new ApplyToJobController(ctx.getSeekerHomeRepository());
        if (type == SavedJobsController.class)
            return new SavedJobsController(ctx.savedJobs());
        if (type == SeekerContactController.class)
            return new SeekerContactController(ctx.contactRepository());
        if (type == RemoveSavedJobController.class)
            return new RemoveSavedJobController(ctx.savedJobs());

        // Seeker controllers receive only the repository they need.
        // The signed-in user comes from Router.context(), like the employer controllers.
        if (type == MyProfileController.class)
            return new MyProfileController(ctx.profiles());
        if (type == ProfileEditController.class)
            return new ProfileEditController(ctx.profiles());
        if (type == UpdateProfileFileController.class)
            return new UpdateProfileFileController(ctx.profiles());
        if (type == FilesReadyController.class)
            return new FilesReadyController(ctx.profiles());
        if (type == WithdrawApplicationController.class)
            return new WithdrawApplicationController(ctx.jobApplications());

        if (type == EmployerDashboard.class)
            return new EmployerDashboard(ctx.employerRepository());
        if (type == CreateJobController.class)
            return new CreateJobController(ctx.employerRepository());
        if (type == JobOverview.class)
            return new JobOverview(ctx.employerRepository());
        if (type == JobApplicants.class)
            return new JobApplicants(ctx.employerRepository());
        if (type == ViewApplicant.class)
            return new ViewApplicant(ctx.employerRepository());
        if (type == ContactAdmin.class)
            return new ContactAdmin(ctx.contactRepository());
        if (type == PaymentController.class)
            return new PaymentController(ctx.employerRepository());


        return noArg(type);   // controllers that need nothing
    }

    private static Object noArg(Class<?> type) {
        try { return type.getDeclaredConstructor().newInstance(); }
        catch (ReflectiveOperationException e) {
            throw new IllegalStateException("No usable constructor for " + type.getName(), e);
        }
    }
}
