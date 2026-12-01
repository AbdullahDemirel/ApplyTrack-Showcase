// Shortened excerpt: InterviewFlowIT. Helpers and pagination assertions omitted.
@Test
void pastInterviewsAreOwnerScopedNewestFirstAndPaginated() throws Exception {
    String app = application(owner);
    UUID older = seed(app, NOW.minus(400, ChronoUnit.DAYS));
    UUID recent = seed(app, NOW.minus(1, ChronoUnit.HOURS));
    seed(app, NOW);
    seed(app, NOW.plus(1, ChronoUnit.DAYS));
    seed(application(stranger), NOW.minus(1, ChronoUnit.MINUTES));
    var first = request(HttpMethod.GET, "/api/v1/interviews/past?size=1", owner, null);
    assertThat(first.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(first.getHeaders().getCacheControl()).contains("no-store");
    assertThat(json(first).get("totalElements").asInt()).isEqualTo(2);
    assertThat(json(first).get("content").get(0).get("id").asText()).isEqualTo(recent.toString());
}
