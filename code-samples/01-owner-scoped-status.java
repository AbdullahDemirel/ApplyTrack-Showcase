// Excerpt: ApplicationService. Enclosing class and imports omitted.
@Transactional
public ApplicationResponse changeStatus(UUID userId, UUID id, ChangeStatusRequest request) {
    var application = owned(userId, id);
    checkVersion(application, request.version());
    if (application.getStatus() != request.status()) {
        history.save(new ApplicationStatusHistory(application, application.getStatus(), request.status()));
        application.changeStatus(request.status());
        applications.flush();
    }
    return ApplicationMapper.toResponse(application);
}

private JobApplication owned(UUID userId, UUID id) {
    return applications.findByIdAndUser_Id(id, userId).orElseThrow(() ->
            new ApiException(HttpStatus.NOT_FOUND, "APPLICATION_NOT_FOUND", "Application not found."));
}
