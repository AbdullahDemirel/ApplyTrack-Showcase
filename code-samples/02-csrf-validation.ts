// Excerpt: BFF security helper. Line breaks expanded for readability.
import { timingSafeEqual } from 'node:crypto';
export function validCsrf(
  origin: string | null, expectedOrigin: string,
  header: string | null, cookie: string | undefined
): boolean {
  if (origin !== expectedOrigin || !header || !cookie ||
      !/^[a-f0-9]{64}$/.test(header) || !/^[a-f0-9]{64}$/.test(cookie)) {
    return false;
  }
  return timingSafeEqual(Buffer.from(header), Buffer.from(cookie));
}
