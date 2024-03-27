import _ from 'lodash';
function snakeToCamel(obj) {
    if (_.isArray(obj)) {
        return obj.map((v) => snakeToCamel(v));
    }
    if (_.isObject(obj)) {
        return _.mapValues(_.mapKeys(obj, (v, k) => _.camelCase(k)), (v) => snakeToCamel(v));
    }
    return obj;
}
//# sourceMappingURL=lodash.js.map