import _ from 'lodash';

// Builds the text shown on the operator console for a crane alert.
export function renderAlert(alert) {
  const compiled = _.template(alert.message);
  return compiled({ crane: alert.crane, level: alert.level });
}
